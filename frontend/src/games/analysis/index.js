import React, { useState } from "react";
import { Table } from "reactstrap";
import tokenService from "../../services/token.service";
import useFetchState from "../../util/useFetchState";
import getErrorModal from "../../util/getErrorModal";

const jwt = tokenService.getLocalAccessToken();

export default function GameAnalysis({ gameId }) {
  const [message, setMessage] = useState(null);
  const [visible, setVisible] = useState(false);
  const [analysis] = useFetchState(
    null,
    `/api/v1/games/${gameId}/analysis`,
    jwt,
    setMessage,
    setVisible
  );

  const modal = getErrorModal(setVisible, visible, message);

  if (!analysis) {
    return <div>{modal}</div>;
  }

  const commentaries = analysis.commentaries || [];
  const evaluations = analysis.evaluations || [];

  return (
    <div>
      {modal}
      <h1 className="text-center">Game analysis - {analysis.event}</h1>

      {commentaries.length > 0 && (
        <Table aria-label="commentaries" className="mt-4">
          <thead>
            <tr>
              <th>Date</th>
              <th>Title</th>
              <th>Comment</th>
            </tr>
          </thead>
          <tbody>
            {commentaries.map((c, index) => (
              <tr key={index}>
                <td>{c.createdAt}</td>
                <td>{c.title}</td>
                <td>{c.text}</td>
              </tr>
            ))}
          </tbody>
        </Table>
      )}

      {evaluations.length > 0 && (
        <Table aria-label="evaluations" className="mt-4">
          <thead>
            <tr>
              <th>Move</th>
              <th>Depth</th>
              <th>Mate</th>
            </tr>
          </thead>
          <tbody>
            {evaluations.map((e, index) => (
              <tr key={index}>
                <td>{e.move}</td>
                <td>{e.depth}</td>
                <td>{e.mateIn !== null && e.mateIn !== undefined ? e.mateIn : "-"}</td>
              </tr>
            ))}
          </tbody>
        </Table>
      )}
    </div>
  );
}
